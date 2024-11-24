package com.ruoyi.web.controller.ws;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.WsMngProject;
import com.ruoyi.system.domain.WsMngStaffEvaluation;
import com.ruoyi.system.domain.WsMngStaffMark;
import com.ruoyi.system.service.IWsMngProjectService;
import com.ruoyi.system.service.IWsMngStaffEvaluationService;
import com.ruoyi.system.service.IWsMngStaffMarkService;
import javafx.util.Pair;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 员工周期评估Controller
 * 
 * @author ruoyi
 * @date 2024-11-15
 */
@Controller
@RequestMapping("/ws/evaluation")
public class WsMngStaffEvaluationController extends BaseController
{
    private static final Logger log = LoggerFactory.getLogger(WsMngStaffEvaluationController.class);

    private String prefix = "ws/evaluation";

    @Autowired
    private IWsMngStaffEvaluationService wsMngStaffEvaluationService;

    @Autowired
    private IWsMngProjectService wsMngProjectService;

    @Autowired
    private IWsMngStaffMarkService wsMngStaffMarkService;


    @RequiresPermissions("ws:evaluation:view")
    @GetMapping()
    public String evaluation()
    {
        return prefix + "/evaluation";
    }

    /**
     * 查询员工周期评估列表
     */
    @RequiresPermissions("ws:evaluation:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(WsMngStaffEvaluation wsMngStaffEvaluation)
    {
        startPage();
        List<WsMngStaffEvaluation> list = wsMngStaffEvaluationService.selectWsMngStaffEvaluationList(wsMngStaffEvaluation);


        return getDataTable(list);
    }

    /**
     * 导出员工周期评估列表
     */
    @RequiresPermissions("ws:evaluation:export")
    @Log(title = "员工周期评估", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(WsMngStaffEvaluation wsMngStaffEvaluation)
    {
        List<WsMngStaffEvaluation> list = wsMngStaffEvaluationService.selectWsMngStaffEvaluationList(wsMngStaffEvaluation);
        ExcelUtil<WsMngStaffEvaluation> util = new ExcelUtil<WsMngStaffEvaluation>(WsMngStaffEvaluation.class);
        return util.exportExcel(list, "员工周期评估数据");
    }

    /**
     * 新增员工周期评估
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存员工周期评估
     */
    @RequiresPermissions("ws:evaluation:add")
    @Log(title = "员工周期评估", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(WsMngStaffEvaluation wsMngStaffEvaluation) throws JsonProcessingException {
        // 获取开始和结束日期
        Date startDate = wsMngStaffEvaluation.getStartTime();
        Date endDate = wsMngStaffEvaluation.getEndTime();

        // 获取项目表数据
        WsMngProject wsMngProject = new WsMngProject();
        List<WsMngProject> projects = wsMngProjectService.selectWsMngProjectList(wsMngProject);

        // 获取员工评分表数据
        WsMngStaffMark wsMngStaffMark = new WsMngStaffMark();
        List<WsMngStaffMark> staffMarks = wsMngStaffMarkService.selectWsMngStaffMarkList(wsMngStaffMark);


        // 项目分统计
        // <人名，项目id> - <评分，工日>
        Map<Pair<String, Long>, Pair<Double, Integer>> markMap = new HashMap<>();
        // 项目名 - 项目id
        Map<String, Long> projectIdNameMap = new HashMap<>();
        // 项目名 - 项目时间
        Map<String, Date> projectDataNameMap = new HashMap<>();

        // 员工名
        Map<String, Long> staffNameIdMap = new HashMap<>();


        Set<String> staffNames = new HashSet<>();
        Set<Long> projectIds = new HashSet<>();

        for (WsMngStaffMark staffMark : staffMarks) {
            Long projectId = staffMark.getProjectId();
            String projectName = staffMark.getProjectName();

            projectIdNameMap.putIfAbsent(projectName, projectId);
            staffNameIdMap.putIfAbsent(staffMark.getStaffName(), staffMark.getStaffId());
        }

        for (WsMngProject project : projects) {

            String projectName = project.getProjectName();
            Date arrangeStaffTime = project.getArrangeStaffTime();
            projectDataNameMap.putIfAbsent(projectName, arrangeStaffTime);
        }
        for (WsMngStaffMark staffMark : staffMarks) {
            // 获取当前评论项目的人员编排日期
            Date arrangeStaffTime = projectDataNameMap.get(staffMark.getProjectName());

            if (!isDateInRange(arrangeStaffTime, startDate, endDate)) {
                continue;
            }
            Long projectId = staffMark.getProjectId();
            String projectName = staffMark.getProjectName();

            String staffName = staffMark.getStaffName();

            // 创建 key
            Pair<String, Long> key = new Pair<>(staffName, projectId);

            // 使用 computeIfAbsent 检查 map 中是否已有该员工在该项目的评分记录
            Pair<Double, Integer> existingPair = markMap.computeIfAbsent(key, k -> new Pair<>(0.0, 0));

            // 计算新的评分总和和评分次数
            Double updatedScore = existingPair.getKey() + staffMark.getScore().doubleValue();  // 累加评分
            Integer updatedCount = existingPair.getValue() + 1;  // 增加评分次数

            // 创建新的 Pair 并替换旧的 Pair
            markMap.put(key, new Pair<>(updatedScore, updatedCount));

            staffNames.add(staffName);
            projectIds.add(projectId);
        }

        // 工日统计
        Map<Pair<String, Long>, Integer> daysMap = new HashMap<>();

        for (WsMngProject project : projects) {

            Date arrangeStaffTime = project.getArrangeStaffTime();

            if (!isDateInRange(arrangeStaffTime, startDate, endDate)) {
                continue;
            }
            String projectName = project.getProjectName();

            // 各个角色的工日
            String ownerName = project.getOwnerName();
            Integer ownerWorkday = project.getOwnerWorkday();

            String mapMakerName = project.getMapMakerName();
            Integer mapMakerWorkday = project.getMapMakerWorkday();

            String designerName = project.getDesignerName();
            Integer designerWorkday = project.getDesignerWorkday();

            String proofReaderName = project.getProofReaderName();
            Integer proofReaderWorkday = project.getProofReaderWorkday();

            String reviewerName = project.getReviewerName();
            Integer reviewerWorkday = project.getReviewerWorkday();

            // 处理项目中的各个角色的工日统计
            // 负责人的工日统计
            Long projectId = projectIdNameMap.get(projectName);
            addWorkdayToMap(daysMap, projectId, ownerName, ownerWorkday);

            // 制图人的工日统计
            addWorkdayToMap(daysMap, projectId, mapMakerName, mapMakerWorkday);

            // 设计人的工日统计
            addWorkdayToMap(daysMap, projectId, designerName, designerWorkday);

            // 校对人的工日统计
            addWorkdayToMap(daysMap, projectId, proofReaderName, proofReaderWorkday);

            // 审核人的工日统计
            addWorkdayToMap(daysMap, projectId, reviewerName, reviewerWorkday);
        }

        // 最后统计
        List<Double> resultMark = new ArrayList<>();
        List<Integer> resultDays = new ArrayList<>();
        List<List<Pair<Double, Integer>>> markWorkday = new ArrayList<>();
        for (String staffName : staffNames) {
            double count = 0;
            int countDays = 0;
            List<Pair<Double, Integer>> markWorkdayTemp = new ArrayList<>();
            for (Long projectId : projectIds) {
                Pair<String, Long> key = new Pair<>(staffName, projectId);
                // 获取评分 及 人数
                Pair<Double, Integer> scoreInfo = markMap.get(key);
                if(scoreInfo == null){
                    markWorkdayTemp.add(new Pair<>(0.0, 0));
                    continue;
                }

                Integer day = daysMap.get(key);

                markWorkdayTemp.add(new Pair<>(scoreInfo.getKey() / scoreInfo.getValue(), day));
                count += scoreInfo.getKey() / scoreInfo.getValue() * day;
                countDays += day;
            }
            double mark = count / countDays;
            resultDays.add(countDays);
            markWorkday.add(markWorkdayTemp);
            resultMark.add(mark);

        }

        // 创建一个Map来存储最终的评估数据
        Map<String, Object> evaluationData = new HashMap<>();
        List<Map<String, Object>> staffEvaluations = new ArrayList<>();

        // 遍历每个员工
        int staffIndex = 0;
        for (String staffName : staffNames) {
            Map<String, Object> staffData = new HashMap<>();
            staffData.put("staffName", staffName);
            staffData.put("staffId", staffNameIdMap.get(staffName));
            staffData.put("countWorkdays", resultDays.get(staffIndex));

            // 添加该员工在各个项目中的评分和工日
            Map<String, Map<String, Object>> projectScores = new HashMap<>();
            int projectIndex = 0;
            for (Long projectId : projectIds) {
                Map<String, Object> scoreAndDays = new HashMap<>();
                Pair<Double, Integer> markDaysPair = markWorkday.get(staffIndex).get(projectIndex);
                scoreAndDays.put("score", markDaysPair.getKey());
                scoreAndDays.put("workdays", markDaysPair.getValue());
                projectScores.put(projectId.toString(), scoreAndDays);
                projectIndex++;
            }
            staffData.put("projects", projectScores);
            
            // 添加最终评分
            staffData.put("finalScore", resultMark.get(staffIndex));

            System.out.println("staffIndex:" + staffIndex);
            System.out.println(resultDays.get(staffIndex));
            staffEvaluations.add(staffData);
            staffIndex++;
        }
        
        evaluationData.put("evaluations", staffEvaluations);
        
        // 将Map转换为JSON字符串
        String jsonResult = new ObjectMapper().writeValueAsString(evaluationData);
        
        // 保存到数据库
        wsMngStaffEvaluation.setEvaluationDetail(jsonResult);
        wsMngStaffEvaluationService.insertWsMngStaffEvaluation(wsMngStaffEvaluation);

        return AjaxResult.success("统计成功");
    }
    private void addWorkdayToMap(Map<Pair<String, Long>, Integer> daysMap, Long projectId, String roleName, Integer workday) {
        if (workday == null) {
            return;  // 如果工日为 null，跳过
        }

        // 将工日转换为 double 类型
        double workdayDouble = workday.doubleValue();

        // 使用 Pair 作为 Map 的 key，角色名称与项目 ID 组成唯一标识
        Pair<String, Long> key = new Pair<>(roleName, projectId);

        // 获取当前 Map 中的工日统计，如果没有则初始化为 0
        Integer currentWorkday = daysMap.getOrDefault(key, 0);

        // 累加工日统计
        daysMap.put(key, currentWorkday + (int) workdayDouble);  // 将 double 转换为 int
    }
    private boolean isDateInRange(Date date, Date startDate, Date endDate) {
        return !date.before(startDate) && !date.after(endDate);
    }

    /**
     * 修改员工周期评估
     */
    @RequiresPermissions("ws:evaluation:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        WsMngStaffEvaluation wsMngStaffEvaluation = wsMngStaffEvaluationService.selectWsMngStaffEvaluationById(id);
        mmap.put("wsMngStaffEvaluation", wsMngStaffEvaluation);
        return prefix + "/edit";
    }

    /**
     * 修改保存员工周期评估
     */
    @RequiresPermissions("ws:evaluation:edit")
    @Log(title = "员工周期评估", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(WsMngStaffEvaluation wsMngStaffEvaluation)
    {
        return toAjax(wsMngStaffEvaluationService.updateWsMngStaffEvaluation(wsMngStaffEvaluation));
    }

    /**
     * 删除员工周期评估
     */
    @RequiresPermissions("ws:evaluation:remove")
    @Log(title = "员工周期评估", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(wsMngStaffEvaluationService.deleteWsMngStaffEvaluationByIds(ids));
    }

    /**
     * 查看评估详情
     */
    @RequiresPermissions("ws:evaluation:detail")
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        WsMngStaffEvaluation evaluation = wsMngStaffEvaluationService.selectWsMngStaffEvaluationById(id);
        
        // 解析JSON字符串
        try {
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> evaluationData = mapper.readValue(evaluation.getEvaluationDetail(), Map.class);
            mmap.put("evaluationData", evaluationData);
        } catch (Exception e) {
            log.error("解析评估详情JSON失败", e);
            mmap.put("evaluationData", new HashMap<>());
        }
        
        mmap.put("evaluation", evaluation);
        return prefix + "/evaluationDetail";
    }

    @GetMapping("/evaluationDetailStaff/{staffId}")
    public String getEvaluationDetailStaff(@PathVariable("staffId") Long staffId, ModelMap mmap) {
        // 根据 staffId 获取数据
        WsMngStaffEvaluation evaluation = wsMngStaffEvaluationService.selectWsMngStaffEvaluationById(staffId);
        
        if (evaluation == null) {
            // 如果没有找到对应的评估，返回 404 页面或其他处理
            return "404"; // 或者返回一个错误页面
        }

        // 解析 JSON 字符串
        try {
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> evaluationData = mapper.readValue(evaluation.getEvaluationDetail(), Map.class);
            mmap.put("evaluationData", evaluationData);
        } catch (Exception e) {
            log.error("解析评估详情JSON失败", e);
            mmap.put("evaluationData", new HashMap<>());
        }
        
        mmap.put("evaluation", evaluation);
        return "evaluationDetailStaff"; // 返回视图名称
    }
}

package com.ruoyi.common.filter;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 排除JSON敏感属性
 *
 * @author ruoyi
 */
@JsonFilter("PropertyPreExcludeFilter")
public class PropertyPreExcludeFilter extends SimpleBeanPropertyFilter {

	private final Set<String> excludes = new HashSet<>();

	public PropertyPreExcludeFilter() {
	}

	public PropertyPreExcludeFilter addExcludes(String... filters) {
		if (filters != null) {
			this.excludes.addAll(Arrays.asList(filters));
		}
		return this;
	}

	@Override
	protected boolean include(com.fasterxml.jackson.databind.ser.BeanPropertyWriter writer) {
		return !excludes.contains(writer.getName());
	}

	@Override
	protected boolean include(com.fasterxml.jackson.databind.ser.PropertyWriter writer) {
		return !excludes.contains(writer.getName());
	}

	public static FilterProvider createFilterProvider(String... excludeProperties) {
		PropertyPreExcludeFilter filter = new PropertyPreExcludeFilter();
		if (excludeProperties != null) {
			filter.addExcludes(excludeProperties);
		}
		return new SimpleFilterProvider().addFilter("PropertyPreExcludeFilter", filter);
	}
}

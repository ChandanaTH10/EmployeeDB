package com.mvc.ems;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import com.mvc.ems.config.AppConfig;

public class WebInitializer extends AbstractAnnotationConfigDispatcherServletInitializer{

	@Override
	protected Class<?>[] getRootConfigClasses() {
		
		return null;
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		
		return new Class[] {AppConfig.class};
		//it is like ApplicationContext ac=new ACAC
	}

	@Override
	protected String[] getServletMappings() {
		
		return new String[] {"/"};
	}

}

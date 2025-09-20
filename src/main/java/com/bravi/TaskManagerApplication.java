package com.bravi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TaskManagerApplication {

    private static final Logger log = LoggerFactory.getLogger(TaskManagerApplication.class);

    public static void main(String[] args) {
        log.info("Desde main");
        log.debug("Desde main");
        log.warn("Desde main");
        log.trace("Desde main");
        log.error("Desde main");
    }

}

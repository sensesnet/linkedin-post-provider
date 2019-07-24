package config;

import org.apache.log4j.Logger;
import util.PropertyReader;

import java.io.Serializable;
import java.util.Properties;

/**
 * @author sensesnet <br />
 * Copyright 2019 Eshted LLC. All rights reserved.
 * <p>
 * Application config class
 */

public class ApplicationConfig implements Serializable {

    private static final long serialVersionUID = 1546153133100666389L;

    private final Logger log = Logger.getLogger(ApplicationConfig.class);
    private static final String PROPERTIES = "local.properties";
    private static final String URL = "base.url";
    private static final String DRIVER_NAME = "driver.name";

    private String iDriverName;
    private String iBaseUrl;

    private static ApplicationConfig instance;

    private ApplicationConfig() {
        if (PropertyReader.getInstance() != null) {
            Properties props = PropertyReader.getInstance().getProperties(PROPERTIES);
            setBaseUrl(props.getProperty(URL));
            setDriverName(props.getProperty(DRIVER_NAME));
        }
    }

    public static ApplicationConfig getInstance() {
        if (instance == null) {
            instance = new ApplicationConfig();
        }
        return instance;
    }

    public String getDriverName() {
        return iDriverName;
    }

    private void setDriverName(String iDriverName) {
        this.iDriverName = iDriverName;
        log.info("Driver name: " + this.iDriverName);
    }

    public String getBaseUrl() {
        return iBaseUrl;
    }

    private void setBaseUrl(String iBaseUrl) {
        this.iBaseUrl = iBaseUrl;
        log.info("Base url: " + this.iBaseUrl);
    }

    @Override
    public String toString()
    {
        return "ApplicationConfig{" +
                "iDriverName='" + iDriverName + '\'' +
                ", iBaseUrl='" + iBaseUrl + '\'' +
                '}';
    }
}

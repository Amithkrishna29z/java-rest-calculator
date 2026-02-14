package com.amith.calculator.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Application Configuration for the JAX-RS (Jakarta RESTful Web Services)
 * application.
 * This class extends {@link Application} and serves as the main entry point
 * for configuring the REST resources and providers.
 */
@ApplicationPath("/api")
public class AppConfig extends Application {

}

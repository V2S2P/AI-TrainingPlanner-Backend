package app.Domain_Backend.security;

import io.javalin.security.RouteRole;

public enum Roles implements RouteRole {
    USER,
    ADMIN,
    ANYONE
}

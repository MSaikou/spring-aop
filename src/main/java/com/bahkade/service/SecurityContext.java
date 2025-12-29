package com.bahkade.service;

public class SecurityContext {
    private static String username = "";
    private static String password = "";
    private static String[] roles = {};

    public static void authenticate(String user, String pwd, String[] rls) {
        if (user.equals("root") && pwd.equals("1234")) {
            username = user;
            password = pwd;
            roles = rls;
        } else {
            throw new RuntimeException("Bad Credentials");
        }
    }

    public static boolean hasRole(String role) {
        for (String r : roles) {
            if (r.equals(role)) return true;
        }
        return false;
    }
}

package edu.agh.wfiis.solid.ocp.task2;

import javax.servlet.http.Cookie;


public class DefaultCookie implements CookieCreator {
    @Override
    public Cookie create(String value) {
        Cookie cookie = new Cookie("default", value);
        cookie.setPath("/applications/" + value);
        return cookie;
    }
}

package edu.agh.wfiis.solid.ocp.task2;

import javax.servlet.http.Cookie;

public class CookieFactory {

    public Cookie create(HeaderType headerType, String value) {
        return headerType.createCookie(value);
    }
}

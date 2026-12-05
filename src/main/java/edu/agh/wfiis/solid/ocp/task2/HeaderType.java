package edu.agh.wfiis.solid.ocp.task2;

import javax.servlet.http.Cookie;

public enum HeaderType {
    SESSION {
        @Override
        Cookie createCookie(String value) {
            Cookie cookie = new Cookie(name(), value);
            cookie.setMaxAge(1000);
            cookie.setSecure(true);
            cookie.setDomain("security");
            return cookie;
        }
    },
    ISM {
        @Override
        Cookie createCookie(String value) {
            Cookie cookie = new Cookie(name(), value);
            cookie.setDomain("ism");
            cookie.setSecure(true);
            return cookie;
        }
    },
    REQUEST {
        @Override
        Cookie createCookie(String value) {
            Cookie cookie = new Cookie("default", value);
            cookie.setPath("/applications/" + value);
            return cookie;
        }
    };

    abstract Cookie createCookie(String value);
}

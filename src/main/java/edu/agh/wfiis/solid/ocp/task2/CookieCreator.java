package edu.agh.wfiis.solid.ocp.task2;

import javax.servlet.http.Cookie;

public interface CookieCreator {
    Cookie create(String value);
}

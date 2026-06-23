package com.wissensalt.test.sar;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: IAuthenticationService.java
 * Package: com.wissensalt.test.sar
 */


import com.wissensalt.test.sar.exception.ServiceException;
import com.wissensalt.test.sar.model.User;
import org.springframework.security.web.authentication.logout.LogoutHandler;

import jakarta.servlet.http.HttpServletResponse;

/**
 * Created on 5/17/18.
 *
 * @author <a href="mailto:fauzi.knightmaster.achmad@gmail.com">Achmad Fauzi</a>
 */
public interface IAuthenticationService extends LogoutHandler {

    User login(String p_UserName) throws ServiceException;

    void updateStatusLoggedIn(User p_User) throws ServiceException;

    void updateStatusLoggedOut(String p_UserName) throws ServiceException;

    void logoutJwt(HttpServletResponse httpServletResponse, String p_CookieName) throws ServiceException;
}

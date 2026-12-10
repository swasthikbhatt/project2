package com.example.project2.controller;

import com.example.project2.beanscopes.SingletonScope;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** session scope: one instance per HTTP session. (Lazily initialized)
 *  Unlike request scope which was for 1 http request, this is 1 object/bean for one complete session.
 */

/** The problem
 *  HTTP has no memory. Every request reaches the server like a stranger. The server can't tell whether request 1 and request 2 came from the same person.
 *
 *  Example without a session:
 *  You log in with your username and password.
 *  You click "My Orders".
 *  Server: "Who are you? I don't know you." (it forgot you logged in a second ago)
 *  You would have to send your password on every single click. That is not practical.
 *
 *  The solution -> HttpSession, What is HttpSession?
 *  HttpSession is a Java object that the server (Tomcat which embedded in spring boot) creates for each user. It is a small storage box on the server, linked to one user, where you can keep that user's data between requests.
 ** HttpSession session = request.getSession();
 *  session.setAttribute("username", "Swasthik");   // store
 *  String name = (String) session.getAttribute("username");  // read later
 *  It works like a Map<String, Object> that belongs to one user.
 *
 *  How the server knows which box is yours
 *  First request/First time when u hit api for example login: server creates a session and gives it a number, e.g. JSESSIONID=ABC123.
 *  Server sends this number(JSESSIONID) to the browser as a cookie.
 *  Browser sends the number back automatically on every later request.
 *  Server uses the number to open your box.
 *  (The data stays on the server. The browser holds only the number.)
 *
 *  Simple example flow
 *  You log in → server stores username = Swasthik in your session.
 *  You open /orders → browser sends JSESSIONID → server finds your session → "Ah, Swasthik, here are your orders."
 *  You click logout → session.invalidate() → box deleted.
 *  Or you stay idle for 30 minutes → the server deletes the session automatically.
 *
 *  Why we need it (real uses)
 *  Use	What the session remembers
 *  Login	"This user already logged in", so no password on every click
 *  Shopping cart	Items added so far
 *  Multi-step forms	Data from step 1 while the user is on step 2
 *  User preferences	Language, theme, etc. during the visit
 *
 *  One precise correction: a session belongs to a browser, not to a person. The session is tied to the JSESSIONID cookie, so:
 *  Same user, same browser, many tabs: same session (cookies are shared across tabs).
 *  Same user, Chrome and Firefox: two sessions (two separate cookie jars), so two separate session-scoped beans.
 *  Same user, phone and laptop: two sessions.
 *  Two different users on two different browsers: two sessions.
 *
 *  So "1 user = 1 session" is a good rule of thumb, but the real rule is 1 browser (cookie) = 1 session.
 *
 *  And "one bean" means one bean per session-scoped class.
 *  If you have UserCart and UserPreferences both with @SessionScope, one session holds two beans:
 *  Session ABC123 → { scopedTarget.userCart → UserCart@111,
 *                    scopedTarget.userPreferences → UserPreferences@222 }
 */
@RestController
@Scope("session")
public class SessionScopeController
{
    static int counter = 0;

    @Autowired
    SingletonScope singletonScope;

    public SessionScopeController()
    {
        System.out.println("SessionScopeController session bean Created in constructor -> " + ++counter);
    }

    @PostConstruct
    public void init()
    {
        System.out.println("SessionScopeController object hashcode = " + this.hashCode() + " SingletonScope object hashcode = " + singletonScope.hashCode());
    }


    /* when we hit for the first time: http://localhost:8081/fetchUser, HttpSession gets created
       SessionScopeController object will get created.
       Check dependency i.e SingletonScope, SingletonScope already got created during application startup, so that gets injected.
       Next @PostConstruct will be called.
       when we hit http://localhost:8081/fetchUser again : session is already running
       We won't create the SessionScopeController object again.
       when we hit http://localhost:8081/fetchUser one more time : session is already running
       We won't create the SessionScopeController object again.
     */
    @GetMapping("/fetchUser")
    public String fetchUser(HttpServletRequest request)
    {
        System.out.println("Fetching..........");
        HttpSession session = request.getSession();
        System.out.println("session_id=" + session.getId() + " creation_time=" + session.getCreationTime());
        return "Fetch Success";
    }

    @GetMapping("/logOut") // Ends the existing HttpSession
    public String logOut(HttpServletRequest request)
    {
        System.out.println("Logging out..........");
        HttpSession session = request.getSession();
        System.out.println("session_id=" + session.getId() + " creation_time=" + session.getCreationTime());
        session.invalidate();
        return "Logged Out";
    }
}
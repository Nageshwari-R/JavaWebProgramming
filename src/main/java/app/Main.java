package app;

/** Provides a migration hint for users upgrading from the Phase 3 standalone server. */
public class Main {
    /** Explains that the Phase 4 application must run inside a servlet container. */
    public static void main(String[] args) {
        System.out.println("Phase 4 uses Jakarta Servlets and JSP. Build target/travel-auth.war with Maven, then deploy it to Tomcat 10.1.");
    }
}
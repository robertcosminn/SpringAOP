package org.example.aspects;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Around;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect                                                 //aici spunem ca aceasta clasa va fi folosita ca aspect, dar trebuie sa o punem in context Spring
@Component                                              //iar aici o punem in SpringContext pentru a fi managed
public class LoggingAspect {

    private Logger logger = Logger.getLogger(LoggingAspect.class.getName());

    @Around("execution(* org.example.services.CommentService.publishComment(..))")      //la executie, intercepteaza metoda publishComment din clasa CommentService din pachetul services, indiferent de tipul returnat sau parametrii
    public void log(ProceedingJoinPoint joinPoint) throws Throwable{                    //ProceedJoinParameter obiect pe care Spring il da automat in metoda unui aspect cand folosim @Around si ne permite sa: aflam informatii despre metoda interceptata, modificam argumentele, oprim sau continuam executia metodei, executam metoda orginala cu proceed()

        logger.info("Method will execute...");                                     //instructiuni before and after apelarii metodei propriu-zise

        joinPoint.proceed();                                                            //executa metoda originala pe care o intercepteaza aspectul
                                                                                        //se executa metoda, se intercepteaza apelul, iar cand se ajunge la joinPoint.proceed(); aici se executa efectiv publishComment()

        logger.info("Method executed !!");

    }
}

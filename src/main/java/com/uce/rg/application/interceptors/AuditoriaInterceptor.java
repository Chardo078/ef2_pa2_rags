package com.uce.rg.application.interceptors;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditoria
@Interceptor
public class AuditoriaInterceptor {



    @AroundInvoke
    public Object auditar(InvocationContext context)throws Exception{

        System.out.println("SE AUDITO EL METODO ");
 Object nombreMetodo = context.getMethod().getName();
       
 
 
            return context.proceed();
      
        

    }}
        
            
       
    


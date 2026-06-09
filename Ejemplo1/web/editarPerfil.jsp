<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Editar Perfil</title>
        <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600&display=swap" rel="stylesheet">
        
        <style>
            body {
                background: #f8f9fa;
                font-family: 'Inter', sans-serif;
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
                margin: 0;
            }

            .logincomp {
                background: #fff;
                padding: 50px;
                width: 300px;
                border: 1px solid #e5e7eb;
                border-radius: 4px;
            }

            h2 {
                margin: 0 0 24px 0;
                font-size: 28px;         
                font-weight: 500;        
                letter-spacing: -0.5px;  
                color: #111827;          
            }

            .btn-password {
                display: flex;
                justify-content: center;
                align-items: center;
                
                width: 100%; 
                padding: 14px;
                background: #3b82f6;
                color: #fff;
                border: none;
                border-radius: 6px;
                font-weight: 600;
                font-size: 14px;
                text-decoration: none; 
                box-sizing: border-box;
                cursor: pointer;
            }

            .btn-password:hover {
                background: #2563eb;
                color: #fff;
            }
        </style>
    </head>
    <body>
        <jsp:include page="header.jsp" />
        <div class="logincomp">
            <h2> Editar Perfil</h2>
            
            <a href="editarContrasenia.jsp" class="btn-password">Editar Contraseña</a>
        </div>
    </body>
</html>
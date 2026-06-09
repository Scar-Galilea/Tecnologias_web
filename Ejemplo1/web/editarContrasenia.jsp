<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Editar Contraseña</title>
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

            .form-box {
                background: #fff;
                padding: 50px;
                width: 300px;
                border: 1px solid #e5e7eb;
                border-radius: 4px;
            }

            h1 {
                margin: 0 0 24px 0;
                font-size: 28px;
                font-weight: 500;
                letter-spacing: -0.5px;
                color: #111827;
            }

            .input-box {
                margin-bottom: 20px;
            }

            .input-box label {
                display: block;
                margin-bottom: 6px;
                font-size: 14px;
                font-weight: 600;
                color: #374151;
            }

            .input-box input {
                width: 100%;
                padding: 12px;
                border: 1px solid #d1d5db;
                border-radius: 6px;
                box-sizing: border-box;
                font-family: 'Inter', sans-serif;
                font-size: 14px;
            }

            .btn {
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
                cursor: pointer;
                box-sizing: border-box;
                transition: background 0.2s ease;
                margin-top: 8px;
            }

            .btn:hover {
                background: #2563eb;
            }
        </style>
    </head>
    <body>
        <jsp:include page="header.jsp" />
        <div class="form-box">
            <form action="EditarContrasenia" method="post">
                <h1>Editar Contraseña</h1>
                <div class="input-box">
                    <label>Contraseña Antigua</label>
                    <input type="password" name="contraseniaAntigua" placeholder="Introduce tu contraseña actual">
                </div>
                <div class="input-box">
                    <label>Contraseña Nueva</label>
                    <input type="password" name="password" placeholder="Nueva contraseña">
                </div>
                <div class="input-box">
                    <label>Confirma tu Contraseña</label>
                    <input type="password" name="confirmarPassword" placeholder="Repite la nueva contraseña">
                </div>
                <button type="submit" class="btn">Guardar Cambios</button>
            </form>   
        </div>
    </body>
</html>
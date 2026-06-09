<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    
<head>
    
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Login</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap" rel="stylesheet">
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

        h1 {
            margin: 0 0 24px 0;
            font-size: 32px;
        }

        .input-box {
            margin-bottom: 16px;
        }

        .input-box input {
            width: 100%;
            padding: 12px;
            border: 1px solid #d1d5db;
            border-radius: 6px;
            box-sizing: border-box;
        }

        .contenedor-botones {
            display: flex;
            gap: 16px;
        }

        .btn, .btnr {
            flex: 1;
            padding: 14px;
            background: #3b82f6;
            color: #fff;
            border: none;
            border-radius: 6px;
            font-weight: 600;
            cursor: pointer;
            text-decoration: none;
            text-align: center;
        }

    </style>
    
</head>

<body>

    <div class="logincomp">

        <form action="login" method="post">

            <h1>Login</h1>
            <div class="input-box">
                <input type="text" name="correo" placeholder="Correo">
            </div>
            <div class="input-box">
                <input type="password" name="contrasenia" placeholder="Contraseña">
            </div>
            <div class="contenedor-botones">
                <button type="submit" class="btn">Iniciar Sesion</button>
                <a href="formulario.jsp" class="btnr">Registrar</a>
            </div>
        </form>

    </div>

</body>
</html>
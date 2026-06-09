<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Editar Perfil</title>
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
        .form-box {
            background: #fff;
            padding: 40px;
            width: 400px;
            border: 1px solid #e5e7eb;
            border-radius: 8px;
        }
        h1 {
            margin: 0 0 24px 0;
            font-size: 28px;
        }
        .input-box {
            margin-bottom: 16px;
        }
        .input-box label {
            display: block;
            margin-bottom: 6px;
            font-size: 14px;
            color: #374151;
        }
        .input-box input {
            width: 100%;
            padding: 12px;
            border: 1px solid #d1d5db;
            border-radius: 6px;
            box-sizing: border-box;
        }
        .btn {
            width: 100%;
            padding: 12px;
            background: #3b82f6;
            color: #fff;
            border: none;
            border-radius: 6px;
            font-weight: 600;
            cursor: pointer;
        }
    </style>
</head>
<body>

    <div class="form-box">
        <form action="Registro" method="post">
            <h1>Registro</h1>
            <div class="input-box">
                <label>Nombre</label>
                <input type="text" name="nombre" placeholder="Tu nombre">
            </div>
            <div class="input-box">
                <label>Apellido</label>
                <input type="text" name="apellido" placeholder="Tu apellido">
            </div>
            <div class="input-box">
                <label>Correo</label>
                <input type="email" name="correo" placeholder="correo@ejemplo.com">
            </div>
            <div class="input-box">
                <label>Contraseña</label>
                <input type="password" name="contrasenia" placeholder="Nueva contraseña">
            </div>
            <button type="submit" class="btn">Registrarse</button>
        </form>  
    </div>

</body>
</html>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@500;600&display=swap" rel="stylesheet">
    <style>
        .logout-header {
            background: #ffffff;
            border-bottom: 1px solid #e5e7eb;
            padding: 12px 24px;
            display: flex;
            justify-content: flex-end; 
            align-items: center;
            font-family: 'Inter', sans-serif;
            position: fixed;
            top: 0;
            left: 0;
            right: 0;
            z-index: 1000;
        }

        .btn-logout {
            text-decoration: none;
            color: #dc2626; 
            font-size: 14px;
            font-weight: 600;
            padding: 8px 16px;
            border-radius: 6px;
            transition: background 0.2s, color 0.2s;
        }

        .btn-logout:hover {
            background: #fef2f2;
            color: #b91c1c;
        }

        .spacer {
            height: 70px;
        }
    </style>
</head>
<body>
    <div class="logout-header">
        <a href="CerrarSesion" class="btn-logout">Cerrar Sesión</a>
    </div>
    <div class="spacer"></div>
</body>
</html>
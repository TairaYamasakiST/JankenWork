<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Hello Page</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="./styles/styles.css">
</head>
<body>
    <h1>ジャンケン</h1>
    <form action="janken" method="post">
        <p>
            何を出す？
            <select name="hand">
                <option value="rock" selected>グー</option>
                <option value="scissors">チョキ</option>
                <option value="paper">パー</option>
            </select>
        </p>
        <p>
            <button type="submit">対戦！</button>
        </p>
    </form>
</body>
</html>
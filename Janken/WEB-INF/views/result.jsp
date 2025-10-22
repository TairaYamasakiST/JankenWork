<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Hello Page</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="./styles/styles.css">
</head>
<body>
    <h1>結果</h1>
    <div class="result">
      <strong>${result}</strong>
  
      <p>
        自分の手：
        <img src="./images/${myhand}.png">
      </p>
      <p>
        相手の手：
        <img src="./images/${enemyhand}.png">
      </p>
    </div>
</body>
</html>
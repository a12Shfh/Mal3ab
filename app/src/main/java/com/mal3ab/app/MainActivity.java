<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>تطبيقي المتكامل</title>
    <style>
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        body {
            background-color: #f4f7f6;
            color: #333;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .container {
            background: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            width: 100%;
            max-width: 400px;
            text-align: center;
        }
        h2 {
            margin-bottom: 20px;
            color: #2c3e50;
        }
        input {
            width: 100%;
            padding: 12px;
            margin-bottom: 15px;
            border: 1px solid #ddd;
            border-radius: 6px;
            font-size: 16px;
        }
        button {
            background-color: #3498db;
            color: white;
            border: none;
            padding: 12px;
            width: 100%;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
            transition: background 0.3s;
        }
        button:hover {
            background-color: #2980b9;
        }
        #output {
            margin-top: 20px;
            font-size: 18px;
            font-weight: bold;
            color: #27ae60;
        }
    </style>
</head>
<body>

    <div class="container">
        <h2>لوحة التحكم بالتطبيق</h2>
        <input type="text" id="userInput" placeholder="أدخل النص هنا...">
        <button onclick="processData()">تنفيذ العملية</button>
        <div id="output"></div>
    </div>

    <script>
        function processData() {
            const inputVal = document.getElementById('userInput').value;
            const outputDiv = document.getElementById('output');
            
            if (inputVal.trim() === "") {
                outputDiv.style.color = "#e74c3c";
                outputDiv.innerText = "الرجاء إدخال نص أولاً!";
                return;
            }

            outputDiv.style.color = "#27ae60";
            outputDiv.innerText = "تم استقبال: " + inputVal;
        }
    </script>

</body>
</html>

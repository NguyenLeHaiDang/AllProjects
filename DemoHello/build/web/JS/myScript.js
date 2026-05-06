/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */
flag = true;
function fun(x,y,n) {
    var obj = document.getElementById("td" + (x*n + y));
    if (obj.innerHTML==="") {
        obj.innerHTML = flag?"X":"O";
        flag = !flag;
    }
}


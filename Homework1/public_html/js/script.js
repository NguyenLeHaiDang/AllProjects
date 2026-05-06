/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/ClientSide/javascript.js to edit this template
 */
document.addEventListener("DOMContentLoaded", function () {

    const form = document.querySelector("form");
    const resultDiv = document.getElementById("result");
    const inputs = document.querySelectorAll(".form-control");
    const radios = document.querySelectorAll(".input-radio");
    const checkboxes = document.querySelectorAll(".input-checkbox");

    inputs.forEach(input => {
        input.addEventListener("focus", function () {
            input.style.border = "2px solid #4CAF50";
        });

        input.addEventListener("blur", function () {
            input.style.border = "";
        });
    });

    radios.forEach(radio => {
        radio.addEventListener("change", function () {
            radios.forEach(r => r.parentElement.style.backgroundColor = "");
            if (radio.checked) {
                radio.parentElement.style.backgroundColor = "#e6ffe6";
            }
        });
    });

    checkboxes.forEach(box => {
        box.addEventListener("change", function () {
            if (box.checked) {
                box.parentElement.style.backgroundColor = "#e6ffe6";
            } else {
                box.parentElement.style.backgroundColor = "";
            }
        });
    });

    form.addEventListener("input", function () {
        const name = document.getElementById("name");
        const email = document.getElementById("email");
        const age = document.getElementById("age");

        name.style.border =
            name.value.trim() === "" ? "2px solid red" : "2px solid green";

        email.style.border =
            (email.value.trim() === "" || !email.value.includes("@"))
            ? "2px solid red"
            : "2px solid green";

        age.style.border =
            (age.value.trim() === "" || age.value <= 0)
            ? "2px solid red"
            : "2px solid green";
    });
    form.addEventListener("submit", function (e) {
        e.preventDefault();

        const name = document.getElementById("name").value.trim();
        const email = document.getElementById("email").value.trim();
        const age = document.getElementById("age").value.trim();
        const role = document.getElementById("role").value;
        const recommend = document.querySelector('input[name="recommend"]:checked');
        const comments = document.getElementById("comments").value.trim();

        if (!name || !email || !age || !role || !recommend || !comments) {
            alert("All required fields must be filled.");
            return;
        }

        const improvements = Array.from(
            document.querySelectorAll('input[name="improvement"]:checked')
        ).map(cb => cb.value);

        resultDiv.innerHTML = `
            <h3>Submitted Data</h3>
            <p><strong>Name:</strong> ${name}</p>
            <p><strong>Email:</strong> ${email}</p>
            <p><strong>Age:</strong> ${age}</p>
            <p><strong>Role:</strong> ${role}</p>
            <p><strong>Recommendation:</strong> ${recommend.value}</p>
            <p><strong>Improvements:</strong> ${improvements.join(", ") || "None"}</p>
            <p><strong>Comments:</strong> ${comments}</p>
        `;

        form.reset();
    });
    fetch("assets/mock-data.json")
        .then(response => response.json())
        .then(data => {
            const list = document.getElementById("suggestion-list");

            data.commonSuggestions.forEach(item => {
                const li = document.createElement("li");
                li.textContent = item;
                list.appendChild(li);
            });
        })
        .catch(error => {
            console.error("Error fetching mock data:", error);
        });
});
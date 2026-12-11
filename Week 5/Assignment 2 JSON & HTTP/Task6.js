const loadUsersButton = document.getElementById("loadUsers");
const result = document.getElementById("result");

function loadUsers() {
    result.textContent = "Loading...";

    fetch("https://jsonplaceholder.typicode.com/users")
        .then(function(response) {
            if (!response.ok) {
                throw new Error(`Request failed with status ${response.status}`);
            }
            return response.json();
        })
        .then(function(users) {
            result.textContent = "";

            users.forEach(function(user) {
                const card = document.createElement("div");
                card.className = "user-card";

                const name = document.createElement("h2");
                name.textContent = user.name;

                const email = document.createElement("p");
                email.textContent = user.email;

                const city = document.createElement("p");
                city.textContent = user.address.city;

                card.appendChild(name);
                card.appendChild(email);
                card.appendChild(city);
                result.appendChild(card);
            });
        })
        .catch(function(error) {
            result.textContent = `Error loading users: ${error.message}`;
        });
}

loadUsersButton.addEventListener("click", loadUsers);

const postIdInput = document.getElementById("postId");
const loadPostButton = document.getElementById("loadPost");
const result = document.getElementById("result");

function getPost(id) {
    return fetch(`https://jsonplaceholder.typicode.com/posts/${id}`)
        .then(function(res) {

            if (!res.ok) {
                const error = new Error(`Request failed with status ${res.status}`);
                error.status = res.status;
                throw error;
            }
            return res.json();
        });
}

loadPostButton.addEventListener("click", function() {
    const id = postIdInput.value.trim();

    if (id === "") {
        result.textContent = "Enter a post ID.";
        return;
    }

    result.textContent = "Loading...";

    getPost(id)
        .then(function(post) {
            result.textContent = "";

            const title = document.createElement("h2");
            title.textContent = post.title;

            const body = document.createElement("p");
            body.textContent = post.body;

            result.appendChild(title);
            result.appendChild(body);
        })
        .catch(function(error) {
            result.textContent = error.status === 404
                ? "Post not found (404)"
                : `Error loading post: ${error.message}`;
        });
});

// fetch() only rejects on network failures
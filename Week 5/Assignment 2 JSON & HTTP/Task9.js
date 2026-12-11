const postIdInput = document.getElementById("postId");
const loadPostButton = document.getElementById("loadPost");
const loadFirstThreeButton = document.getElementById("loadFirstThree");
const loadingMessage = document.getElementById("loading");
const result = document.getElementById("result");

async function getPostAsync(id) {
    result.textContent = "";
    loadingMessage.hidden = false;

    try {
        const res = await fetch(`https://jsonplaceholder.typicode.com/posts/${id}`);
        if (!res.ok) {
            const error = new Error(`Request failed with status ${res.status}`);
            error.status = res.status;
            throw error;
        }

        const post = await res.json();

        const title = document.createElement("h2");
        title.textContent = post.title;

        const body = document.createElement("p");
        body.textContent = post.body;

        result.appendChild(title);
        result.appendChild(body);
        return post;
    } catch (error) {
        result.textContent = error.status === 404
            ? "Post not found (404)"
            : `Error loading post: ${error.message}`;
        return null;
    } finally {
        loadingMessage.hidden = true;
    }
}

async function loadPostsSequentially() {
    for (const id of [1, 2, 3]) {
        const post = await getPostAsync(id);
        if (post) {
            console.log(post.title);
        }
    }
}

loadPostButton.addEventListener("click", function() {
    const id = postIdInput.value.trim();
    if (id === "") {
        result.textContent = "Enter a post ID.";
        return;
    }

    getPostAsync(id);
});

loadFirstThreeButton.addEventListener("click", loadPostsSequentially);
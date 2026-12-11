const post = {
    title: "My new post",
    body: "This post was created with a POST request.",
    userId: 1
};

fetch("https://jsonplaceholder.typicode.com/posts", {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify(post)
})
    .then(function(res) {
        console.log("Status:", res.status);
        
        if (!res.ok) {
            throw new Error(`Request failed with status ${res.status}`);
        }
        return res.json();
    })
    .then(function(data) {
        console.log("Response JSON:", JSON.stringify(data, null, 2));
        console.log("Assigned ID:", data.id);
    })
    .catch(function(error) {
        console.error("Error creating post:", error.message);
    });

// Status code 201 means new resource created successfully
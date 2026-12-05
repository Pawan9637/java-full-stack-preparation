document.getElementById('userForm').addEventListener('submit', function(event) {
    event.preventDefault();
    
    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;
    const mobile = document.getElementById('mobile').value;
    
    const userData = {
        name: name,
        email: email,
        mobile: mobile
    };
    
    fetch('http://localhost:8080/crud/insertData', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(userData)
    })
    .then(response => {
        if (response.status === 201) {
            return response.json();
        } else {
            throw new Error('Failed to insert data');
        }
    })
    .then(data => {
        showMessage('Data inserted successfully! User ID: ' + data.id, 'success');
        document.getElementById('userForm').reset();
    })
    .catch(error => {
        showMessage('Error: ' + error.message, 'error');
        console.error('Error:', error);
    });
});

function showMessage(message, type) {
    const messageDiv = document.getElementById('message');
    messageDiv.textContent = message;
    messageDiv.className = 'message ' + type;
    messageDiv.style.display = 'block';
    
    setTimeout(() => {
        messageDiv.style.display = 'none';
    }, 5000);
}

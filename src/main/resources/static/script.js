document.getElementById('privacyForm').addEventListener('submit', async function(e) {
    e.preventDefault();
    
    const username = document.getElementById('username').value;
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    
    const requestData = {
        username: username,
        email: email,
        password: password
    };
    
    try {
        const response = await fetch('/api/privacy/check', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(requestData)
        });
        
        if (response.ok) {
            const data = await response.json();
            displayResults(data);
        } else {
            alert('Error checking privacy score. Please try again.');
        }
    } catch (error) {
        console.error('Error:', error);
        alert('Error connecting to server. Please try again.');
    }
});

function displayResults(data) {
    document.getElementById('scoreValue').textContent = data.score;
    document.getElementById('riskLevel').textContent = data.riskLevel;
    
    const riskBadge = document.getElementById('riskBadge');
    riskBadge.className = 'risk-badge';
    
    if (data.riskLevel === 'Low') {
        riskBadge.classList.add('risk-low');
    } else if (data.riskLevel === 'Medium') {
        riskBadge.classList.add('risk-medium');
    } else {
        riskBadge.classList.add('risk-high');
    }
    
    const recommendationsList = document.getElementById('recommendationsList');
    recommendationsList.innerHTML = '';
    
    const recommendations = data.recommendations.split('; ');
    recommendations.forEach(rec => {
        if (rec.trim()) {
            const li = document.createElement('li');
            li.textContent = rec;
            recommendationsList.appendChild(li);
        }
    });
    
    document.getElementById('result').style.display = 'block';
    document.getElementById('result').scrollIntoView({ behavior: 'smooth' });
}

function togglePassword() {
    const passwordInput = document.getElementById('password');
    if (passwordInput.type === 'password') {
        passwordInput.type = 'text';
    } else {
        passwordInput.type = 'password';
    }
}

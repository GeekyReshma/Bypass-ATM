// Bypass ATM Access System - JavaScript

const API_BASE_URL = ''; // Same domain, use relative paths

// Tab management
function showTab(tabName) {
    // Hide all tabs
    const tabs = document.querySelectorAll('.tab-content');
    tabs.forEach(tab => tab.classList.remove('active'));
    
    // Remove active class from all buttons
    const buttons = document.querySelectorAll('.tab-button');
    buttons.forEach(btn => btn.classList.remove('active'));
    
    // Show selected tab
    document.getElementById(tabName + '-tab').classList.add('active');
    
    // Add active class to clicked button
    event.target.classList.add('active');
    
    // Load data for pending tab
    if (tabName === 'pending') {
        loadPendingRequests();
    }
}

// Request Permission Form
document.getElementById('request-form').addEventListener('submit', async (e) => {
    e.preventDefault();
    
    const accountNumber = document.getElementById('account-number').value;
    const requestedAmount = parseFloat(document.getElementById('requested-amount').value);
    const requesterDetails = document.getElementById('requester-details').value;
    
    const resultDiv = document.getElementById('request-result');
    resultDiv.className = 'result-message';
    resultDiv.textContent = 'Processing request...';
    resultDiv.classList.add('info');
    resultDiv.style.display = 'block';
    
    try {
        const response = await fetch('request_permission.php', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                account_number: accountNumber,
                requested_amount: requestedAmount,
                requester_details: requesterDetails
            })
        });
        
        const data = await response.json();
        
        if (response.ok && data.success) {
            resultDiv.textContent = `Success! Permission request created. Request ID: ${data.request_id}`;
            resultDiv.className = 'result-message success';
            document.getElementById('request-form').reset();
        } else {
            resultDiv.textContent = `Error: ${data.error || 'Failed to create request'}`;
            resultDiv.className = 'result-message error';
        }
    } catch (error) {
        resultDiv.textContent = `Error: ${error.message}`;
        resultDiv.className = 'result-message error';
    }
});

// Check Permission Form
document.getElementById('check-form').addEventListener('submit', async (e) => {
    e.preventDefault();
    
    const accountNumber = document.getElementById('check-account-number').value;
    const resultDiv = document.getElementById('check-result');
    resultDiv.className = 'result-message';
    resultDiv.textContent = 'Checking permission...';
    resultDiv.classList.add('info');
    resultDiv.style.display = 'block';
    
    try {
        const response = await fetch(`check_permission.php?account_number=${encodeURIComponent(accountNumber)}`);
        const data = await response.json();
        
        if (data.has_permission) {
            const perm = data.permission;
            const expiryDate = new Date(perm.expiry_date);
            resultDiv.innerHTML = `
                <strong>Active Permission Found!</strong><br>
                Request ID: ${perm.request_id}<br>
                Status: ${perm.status}<br>
                Requested Amount: $${parseFloat(perm.requested_amount).toFixed(2)}<br>
                Expires: ${expiryDate.toLocaleString()}<br>
                Requester Details: ${perm.requester_details}
            `;
            resultDiv.className = 'result-message success';
        } else {
            resultDiv.textContent = 'No active permission found for this account.';
            resultDiv.className = 'result-message error';
        }
    } catch (error) {
        resultDiv.textContent = `Error: ${error.message}`;
        resultDiv.className = 'result-message error';
    }
});

// Load Pending Requests
async function loadPendingRequests() {
    const container = document.getElementById('pending-requests-container');
    container.innerHTML = '<p>Loading pending requests...</p>';
    
    try {
        const response = await fetch('get_pending_requests.php');
        const data = await response.json();
        
        if (data.success && data.requests.length > 0) {
            let html = '<div class="table-container"><table><thead><tr><th>Request ID</th><th>Account</th><th>Account Holder</th><th>Amount</th><th>Request Date</th><th>Requester Details</th><th>Actions</th></tr></thead><tbody>';
            
            data.requests.forEach(request => {
                const requestDate = new Date(request.request_date);
                html += `
                    <tr>
                        <td>${request.request_id}</td>
                        <td>${request.account_number}</td>
                        <td>${request.account_holder_name}</td>
                        <td>$${parseFloat(request.requested_amount).toFixed(2)}</td>
                        <td>${requestDate.toLocaleString()}</td>
                        <td>${request.requester_details}</td>
                        <td>
                            <button class="btn btn-success" onclick="approveRequest(${request.request_id})">Approve</button>
                            <button class="btn btn-danger" onclick="rejectRequest(${request.request_id})">Reject</button>
                        </td>
                    </tr>
                `;
            });
            
            html += '</tbody></table></div>';
            container.innerHTML = html;
        } else {
            container.innerHTML = '<p class="result-message info">No pending requests found.</p>';
        }
    } catch (error) {
        container.innerHTML = `<p class="result-message error">Error loading requests: ${error.message}</p>`;
    }
}

// Approve Request
async function approveRequest(requestId) {
    if (!confirm('Are you sure you want to approve this request?')) {
        return;
    }
    
    try {
        const response = await fetch('approve_permission.php', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ request_id: requestId })
        });
        
        const data = await response.json();
        
        if (response.ok && data.success) {
            alert('Permission approved successfully!');
            loadPendingRequests();
        } else {
            alert(`Error: ${data.error || 'Failed to approve request'}`);
        }
    } catch (error) {
        alert(`Error: ${error.message}`);
    }
}

// Reject Request
async function rejectRequest(requestId) {
    if (!confirm('Are you sure you want to reject this request?')) {
        return;
    }
    
    try {
        const response = await fetch('reject_permission.php', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ request_id: requestId })
        });
        
        const data = await response.json();
        
        if (response.ok && data.success) {
            alert('Permission rejected successfully!');
            loadPendingRequests();
        } else {
            alert(`Error: ${data.error || 'Failed to reject request'}`);
        }
    } catch (error) {
        alert(`Error: ${error.message}`);
    }
}


<?php
/**
 * Request Permission API Endpoint
 * Creates a new permission request for PIN-less withdrawal
 */

require_once 'config.php';
handleCORS();

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    sendJSONResponse(['error' => 'Method not allowed'], 405);
}

// Get JSON input
$input = json_decode(file_get_contents('php://input'), true);

// Validate input
if (!isset($input['account_number']) || !isset($input['requested_amount']) || !isset($input['requester_details'])) {
    sendJSONResponse(['error' => 'Missing required fields'], 400);
}

$accountNumber = $input['account_number'];
$requestedAmount = floatval($input['requested_amount']);
$requesterDetails = $input['requester_details'];

// Validate amount
if ($requestedAmount <= 0) {
    sendJSONResponse(['error' => 'Invalid amount. Amount must be greater than zero.'], 400);
}

$conn = getDBConnection();

// Check if account exists
$stmt = $conn->prepare("SELECT account_number FROM users WHERE account_number = ?");
$stmt->bind_param("s", $accountNumber);
$stmt->execute();
$result = $stmt->get_result();

if ($result->num_rows === 0) {
    $stmt->close();
    $conn->close();
    sendJSONResponse(['error' => 'Account not found'], 404);
}

$stmt->close();

// Create permission request
$stmt = $conn->prepare("INSERT INTO permissions (account_number, status, request_date, expiry_date, requested_amount, requester_details) 
                        VALUES (?, 'PENDING', NOW(), DATE_ADD(NOW(), INTERVAL 1 HOUR), ?, ?)");
$stmt->bind_param("sds", $accountNumber, $requestedAmount, $requesterDetails);

if ($stmt->execute()) {
    $requestId = $conn->insert_id;
    $stmt->close();
    $conn->close();
    
    sendJSONResponse([
        'success' => true,
        'message' => 'Permission request created successfully',
        'request_id' => $requestId
    ], 201);
} else {
    $error = $stmt->error;
    $stmt->close();
    $conn->close();
    sendJSONResponse(['error' => 'Failed to create permission request: ' . $error], 500);
}
?>


<?php
/**
 * Check Permission API Endpoint
 * Checks if an account has an active permission
 */

require_once 'config.php';
handleCORS();

if ($_SERVER['REQUEST_METHOD'] !== 'GET') {
    sendJSONResponse(['error' => 'Method not allowed'], 405);
}

if (!isset($_GET['account_number'])) {
    sendJSONResponse(['error' => 'Missing account_number parameter'], 400);
}

$accountNumber = $_GET['account_number'];
$conn = getDBConnection();

// Get active permission
$stmt = $conn->prepare("SELECT * FROM permissions 
                        WHERE account_number = ? 
                        AND status = 'APPROVED' 
                        AND expiry_date > NOW() 
                        ORDER BY request_id DESC 
                        LIMIT 1");
$stmt->bind_param("s", $accountNumber);
$stmt->execute();
$result = $stmt->get_result();

if ($result->num_rows > 0) {
    $permission = $result->fetch_assoc();
    $stmt->close();
    $conn->close();
    
    sendJSONResponse([
        'has_permission' => true,
        'permission' => $permission
    ]);
} else {
    $stmt->close();
    $conn->close();
    
    sendJSONResponse([
        'has_permission' => false,
        'message' => 'No active permission found'
    ]);
}
?>


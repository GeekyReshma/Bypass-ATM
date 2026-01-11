<?php
/**
 * Get Pending Requests API Endpoint
 * Retrieves all pending permission requests for an account
 */

require_once 'config.php';
handleCORS();

if ($_SERVER['REQUEST_METHOD'] !== 'GET') {
    sendJSONResponse(['error' => 'Method not allowed'], 405);
}

$conn = getDBConnection();

// Get all pending requests
$query = "SELECT p.*, u.name as account_holder_name 
          FROM permissions p 
          JOIN users u ON p.account_number = u.account_number 
          WHERE p.status = 'PENDING' 
          ORDER BY p.request_date DESC";

$result = $conn->query($query);

if ($result) {
    $requests = [];
    while ($row = $result->fetch_assoc()) {
        $requests[] = $row;
    }
    $conn->close();
    sendJSONResponse([
        'success' => true,
        'requests' => $requests
    ]);
} else {
    $conn->close();
    sendJSONResponse(['error' => 'Failed to retrieve requests: ' . $conn->error], 500);
}
?>


<?php
/**
 * Approve Permission API Endpoint
 * Approves a pending permission request
 */

require_once 'config.php';
handleCORS();

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    sendJSONResponse(['error' => 'Method not allowed'], 405);
}

// Get JSON input
$input = json_decode(file_get_contents('php://input'), true);

if (!isset($input['request_id'])) {
    sendJSONResponse(['error' => 'Missing request_id'], 400);
}

$requestId = intval($input['request_id']);
$conn = getDBConnection();

// Update permission status to APPROVED
$stmt = $conn->prepare("UPDATE permissions SET status = 'APPROVED' WHERE request_id = ? AND status = 'PENDING'");
$stmt->bind_param("i", $requestId);

if ($stmt->execute()) {
    if ($stmt->affected_rows > 0) {
        $stmt->close();
        $conn->close();
        sendJSONResponse([
            'success' => true,
            'message' => 'Permission approved successfully'
        ]);
    } else {
        $stmt->close();
        $conn->close();
        sendJSONResponse(['error' => 'Permission not found or already processed'], 404);
    }
} else {
    $error = $stmt->error;
    $stmt->close();
    $conn->close();
    sendJSONResponse(['error' => 'Failed to approve permission: ' . $error], 500);
}
?>


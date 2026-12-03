<?php

$chemin = parse_url($_SERVER['REQUEST_URI'], PHP_URL_PATH);

if (preg_match('#^/patient/[^/]+/?$#', $chemin)) {
    require __DIR__ . '/index.php';
} else {
    http_response_code(404);
    header('Content-Type: application/json; charset=utf-8');
    echo json_encode(['error' => 'Route invalide']);
}

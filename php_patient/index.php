<?php

header('Content-Type: application/json; charset=utf-8');

// Exemple: /patient/1
$chemin = parse_url($_SERVER['REQUEST_URI'], PHP_URL_PATH);
$parties = explode('/', trim($chemin, '/'));

if (count($parties) !== 2 || $parties[0] !== 'patient') {
    http_response_code(404);
    echo json_encode(['error' => 'Route invalide']);
    exit;
}

$id = filter_var($parties[1], FILTER_VALIDATE_INT);

if (!$id || $id < 1) {
    http_response_code(400);
    echo json_encode(['error' => 'Identifiant invalide']);
    exit;
}

$urlApi = 'http://127.0.0.1:8081/api/patients/' . $id;

$options = [
    'http' => [
        'ignore_errors' => true,
        'timeout' => 5,
    ],
];

$reponse = @file_get_contents($urlApi, false, stream_context_create($options));

if ($reponse === false) {
    http_response_code(502);
    echo json_encode(['error' => 'API Spring Boot indisponible']);
    exit;
}

$statut = 0;
if (!empty($http_response_header)) {
    preg_match('/\s([0-9]{3})\s/', $http_response_header[0], $correspondance);
    $statut = isset($correspondance[1]) ? (int) $correspondance[1] : 0;
}

if ($statut === 404) {
    http_response_code(404);
    echo json_encode(['error' => 'Patient introuvable']);
    exit;
}

if ($statut !== 200) {
    http_response_code(502);
    echo json_encode(['error' => 'Réponse inattendue de l’API Spring Boot']);
    exit;
}

echo $reponse;

<?php


header('Content-Type: application/json');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: GET, POST, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type');

$host = 'localhost';
$user = 'root';
$pass = '';      
$dbname = 'mypetshop_db';

$koneksi = mysqli_connect($host, $user, $pass, $dbname);

if (!$koneksi) {
    http_response_code(500);
    echo json_encode([
        'status'  => false,
        'message' => 'Koneksi database gagal: ' . mysqli_connect_error(),
        'data'    => null
    ]);
    exit;
}

mysqli_set_charset($koneksi, 'utf8mb4');


function kirimRespon($status, $message, $data = null) {
    echo json_encode([
        'status'  => $status,
        'message' => $message,
        'data'    => $data
    ]);
    exit;
}

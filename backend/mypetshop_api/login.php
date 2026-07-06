<?php
require 'koneksi.php';


if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    kirimRespon(false, 'Method tidak diizinkan, gunakan POST');
}

$username = mysqli_real_escape_string($koneksi, $_POST['username'] ?? '');
$password = mysqli_real_escape_string($koneksi, $_POST['password'] ?? '');

if ($username === '' || $password === '') {
    kirimRespon(false, 'Username dan password wajib diisi');
}

$sql = "SELECT id_user, username, role FROM user
        WHERE username = '$username' AND password = '$password'
        LIMIT 1";

$hasil = mysqli_query($koneksi, $sql);

if ($hasil && mysqli_num_rows($hasil) > 0) {
    $row = mysqli_fetch_assoc($hasil);
    kirimRespon(true, 'Login berhasil', $row);
} else {
    kirimRespon(false, 'Username atau password salah');
}

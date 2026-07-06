<?php
require 'koneksi.php';


if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    kirimRespon(false, 'Method tidak diizinkan, gunakan POST');
}

$idGrooming = (int) ($_POST['id_grooming'] ?? 0);
$statusBaru = mysqli_real_escape_string($koneksi, $_POST['status_baru'] ?? '');
$validStatus = ['Menunggu', 'Sedang Proses', 'Selesai', 'Batal'];

if ($idGrooming <= 0 || !in_array($statusBaru, $validStatus)) {
    kirimRespon(false, 'Data tidak valid');
}

$sql = "UPDATE transaksi_grooming SET status_antrian = '$statusBaru' WHERE id_grooming = $idGrooming";
if (mysqli_query($koneksi, $sql)) {
    kirimRespon(true, 'Status berhasil diubah');
} else {
    kirimRespon(false, 'Gagal mengubah status: ' . mysqli_error($koneksi));
}

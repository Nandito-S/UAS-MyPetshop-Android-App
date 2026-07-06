<?php
require 'koneksi.php';



if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    kirimRespon(false, 'Method tidak diizinkan, gunakan POST');
}

$nama     = mysqli_real_escape_string($koneksi, $_POST['nama_barang'] ?? '');
$stokAwal = (int) ($_POST['stok_awal'] ?? 0);
$harga    = (int) ($_POST['harga_satuan'] ?? 0);
$idUser   = (int) ($_POST['id_user'] ?? 0);

if ($nama === '' || $stokAwal <= 0 || $harga <= 0 || $idUser <= 0) {
    kirimRespon(false, 'Data tidak lengkap atau tidak valid');
}

mysqli_begin_transaction($koneksi);
try {
    $sql1 = "INSERT INTO barang (nama_barang, stok_tersedia, harga_satuan)
             VALUES ('$nama', $stokAwal, $harga)";
    if (!mysqli_query($koneksi, $sql1)) {
        throw new Exception(mysqli_error($koneksi));
    }
    $idBarang = mysqli_insert_id($koneksi);

    $total = $stokAwal * $harga;
    $sql2 = "INSERT INTO riwayat_stok (id_barang, id_user, jenis_mutasi, kategori_keluar, jumlah, total_harga)
             VALUES ($idBarang, $idUser, 'Masuk', '-', $stokAwal, $total)";
    if (!mysqli_query($koneksi, $sql2)) {
        throw new Exception(mysqli_error($koneksi));
    }

    mysqli_commit($koneksi);
    kirimRespon(true, 'Barang baru berhasil ditambahkan', ['id_barang' => $idBarang]);
} catch (Exception $e) {
    mysqli_rollback($koneksi);
    kirimRespon(false, 'Gagal menambah barang: ' . $e->getMessage());
}

<?php
require 'koneksi.php';



if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    kirimRespon(false, 'Method tidak diizinkan, gunakan POST');
}

$idBarang       = (int) ($_POST['id_barang'] ?? 0);
$jenis          = $_POST['jenis_mutasi'] ?? '';
$kategoriKeluar = mysqli_real_escape_string($koneksi, $_POST['kategori_keluar'] ?? '-');
$jumlah         = (int) ($_POST['jumlah'] ?? 0);
$harga          = (int) ($_POST['harga_satuan'] ?? 0);
$idUser         = (int) ($_POST['id_user'] ?? 0);

if ($idBarang <= 0 || $jumlah <= 0 || $idUser <= 0 || !in_array($jenis, ['Masuk', 'Keluar'])) {
    kirimRespon(false, 'Data tidak lengkap atau tidak valid');
}

$cek = mysqli_query($koneksi, "SELECT stok_tersedia FROM barang WHERE id_barang = $idBarang");
if (!$cek || mysqli_num_rows($cek) === 0) {
    kirimRespon(false, 'Barang tidak ditemukan');
}
$stokSekarang = (int) mysqli_fetch_assoc($cek)['stok_tersedia'];

if ($jenis === 'Keluar' && $jumlah > $stokSekarang) {
    kirimRespon(false, 'Stok tidak mencukupi. Sisa stok: ' . $stokSekarang);
}

$stokBaru = $jenis === 'Keluar' ? $stokSekarang - $jumlah : $stokSekarang + $jumlah;
$total    = $jumlah * $harga;
$kategori = $jenis === 'Keluar' ? $kategoriKeluar : '-';

mysqli_begin_transaction($koneksi);
try {
    $sql1 = "UPDATE barang SET stok_tersedia = $stokBaru, harga_satuan = $harga WHERE id_barang = $idBarang";
    if (!mysqli_query($koneksi, $sql1)) {
        throw new Exception(mysqli_error($koneksi));
    }

    $sql2 = "INSERT INTO riwayat_stok (id_barang, id_user, jenis_mutasi, kategori_keluar, jumlah, total_harga)
             VALUES ($idBarang, $idUser, '$jenis', '$kategori', $jumlah, $total)";
    if (!mysqli_query($koneksi, $sql2)) {
        throw new Exception(mysqli_error($koneksi));
    }

    mysqli_commit($koneksi);
    kirimRespon(true, 'Mutasi stok berhasil disimpan', ['stok_baru' => $stokBaru]);
} catch (Exception $e) {
    mysqli_rollback($koneksi);
    kirimRespon(false, 'Gagal menyimpan mutasi: ' . $e->getMessage());
}

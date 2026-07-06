<?php
require 'koneksi.php';


$sql = "SELECT h.id_pethotel, h.id_pelanggan, h.id_user, p.nama_pelanggan,
               h.jenis_hewan, h.jumlah_hewan, h.nomor_kandang, h.jenis_kamar,
               h.tgl_check_in, h.tgl_check_out, h.total_harga, h.status_reservasi
        FROM transaksi_pethotel h
        JOIN pelanggan p ON p.id_pelanggan = h.id_pelanggan
        ORDER BY h.tgl_check_in ASC";

$hasil = mysqli_query($koneksi, $sql);
if (!$hasil) {
    kirimRespon(false, 'Query gagal: ' . mysqli_error($koneksi));
}

$data = [];
while ($row = mysqli_fetch_assoc($hasil)) {
    $data[] = $row;
}

kirimRespon(true, 'Data pethotel berhasil diambil', $data);

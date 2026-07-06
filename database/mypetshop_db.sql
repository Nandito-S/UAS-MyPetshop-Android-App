

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;



CREATE TABLE `barang` (
  `id_barang` int(11) NOT NULL,
  `nama_barang` varchar(100) NOT NULL,
  `stok_tersedia` int(11) NOT NULL DEFAULT 0,
  `harga_satuan` int(11) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;



INSERT INTO `barang` (`id_barang`, `nama_barang`, `stok_tersedia`, `harga_satuan`) VALUES
(1, 'Whiskas Adult 1kg', 20, 35000),
(2, 'Royal Canin Kitten 2kg', 10, 180000),
(3, 'Pasir Kucing 5L', 4, 45000),
(4, 'Cleo Cat Food', 50, 30000);



CREATE TABLE `pelanggan` (
  `id_pelanggan` int(11) NOT NULL,
  `nama_pelanggan` varchar(100) NOT NULL,
  `no_telepon` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;



INSERT INTO `pelanggan` (`id_pelanggan`, `nama_pelanggan`, `no_telepon`) VALUES
(3, 'Ardhi Yoga', NULL),
(4, 'Siti Maemunah', NULL),
(5, 'Budi', NULL);


CREATE TABLE `riwayat_stok` (
  `id_mutasi` int(11) NOT NULL,
  `id_barang` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `jenis_mutasi` enum('Masuk','Keluar') NOT NULL,
  `kategori_keluar` varchar(30) NOT NULL DEFAULT '-',
  `jumlah` int(11) NOT NULL,
  `total_harga` int(11) NOT NULL,
  `tanggal_mutasi` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;



INSERT INTO `riwayat_stok` (`id_mutasi`, `id_barang`, `id_user`, `jenis_mutasi`, `kategori_keluar`, `jumlah`, `total_harga`, `tanggal_mutasi`) VALUES
(1, 3, 1, 'Keluar', 'Terjual', 3, 135000, '2026-07-06 17:09:23'),
(2, 4, 1, 'Masuk', '-', 50, 1500000, '2026-07-06 17:10:05'),
(3, 3, 1, 'Keluar', 'Terjual', 6, 270000, '2026-07-06 17:10:50'),
(4, 3, 1, 'Keluar', 'Terjual', 2, 90000, '2026-07-06 17:11:09');



CREATE TABLE `transaksi_grooming` (
  `id_grooming` int(11) NOT NULL,
  `id_pelanggan` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `jenis_hewan` varchar(50) NOT NULL,
  `jumlah_hewan` int(11) NOT NULL DEFAULT 1,
  `jenis_layanan` enum('Mandi Reguler','Perawatan Anti Jamur','Perawatan Anti Parasit','Perawatan Menyeluruh') NOT NULL,
  `status_antrian` enum('Menunggu','Sedang Proses','Selesai','Batal') NOT NULL DEFAULT 'Menunggu',
  `tanggal_pesan` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;



INSERT INTO `transaksi_grooming` (`id_grooming`, `id_pelanggan`, `id_user`, `jenis_hewan`, `jumlah_hewan`, `jenis_layanan`, `status_antrian`, `tanggal_pesan`) VALUES
(1, 3, 1, 'Kucing', 2, 'Perawatan Anti Parasit', 'Sedang Proses', '2026-07-06 17:05:36'),
(2, 5, 1, 'Anjing', 2, 'Perawatan Menyeluruh', 'Menunggu', '2026-07-06 17:08:44');



CREATE TABLE `transaksi_pethotel` (
  `id_pethotel` int(11) NOT NULL,
  `id_pelanggan` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `jenis_hewan` varchar(50) NOT NULL,
  `jumlah_hewan` int(11) NOT NULL DEFAULT 1,
  `nomor_kandang` varchar(20) NOT NULL,
  `jenis_kamar` enum('Small','Medium','Large','Extra Large') NOT NULL,
  `tgl_check_in` date NOT NULL,
  `tgl_check_out` date NOT NULL,
  `total_harga` int(11) NOT NULL DEFAULT 0,
  `status_reservasi` enum('Menunggu','Check-in','Check-out') NOT NULL DEFAULT 'Menunggu'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;


INSERT INTO `transaksi_pethotel` (`id_pethotel`, `id_pelanggan`, `id_user`, `jenis_hewan`, `jumlah_hewan`, `nomor_kandang`, `jenis_kamar`, `tgl_check_in`, `tgl_check_out`, `total_harga`, `status_reservasi`) VALUES
(1, 4, 1, 'Kucing', 1, '3', 'Medium', '2026-07-06', '2026-07-09', 180000, 'Menunggu');



CREATE TABLE `user` (
  `id_user` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` enum('Pegawai','Owner') NOT NULL DEFAULT 'Pegawai'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;



INSERT INTO `user` (`id_user`, `username`, `password`, `role`) VALUES
(1, 'Nandito', 'owner123', 'Owner'),
(2, 'pegawai ', 'pegawai123', 'Pegawai');


ALTER TABLE `barang`
  ADD PRIMARY KEY (`id_barang`);


ALTER TABLE `pelanggan`
  ADD PRIMARY KEY (`id_pelanggan`);

ALTER TABLE `riwayat_stok`
  ADD PRIMARY KEY (`id_mutasi`),
  ADD KEY `id_barang` (`id_barang`),
  ADD KEY `id_user` (`id_user`);

ALTER TABLE `transaksi_grooming`
  ADD PRIMARY KEY (`id_grooming`),
  ADD KEY `id_pelanggan` (`id_pelanggan`),
  ADD KEY `id_user` (`id_user`);

ALTER TABLE `transaksi_pethotel`
  ADD PRIMARY KEY (`id_pethotel`),
  ADD KEY `id_pelanggan` (`id_pelanggan`),
  ADD KEY `id_user` (`id_user`);


ALTER TABLE `user`
  ADD PRIMARY KEY (`id_user`),
  ADD UNIQUE KEY `username` (`username`);


ALTER TABLE `barang`
  MODIFY `id_barang` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

ALTER TABLE `pelanggan`
  MODIFY `id_pelanggan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

ALTER TABLE `riwayat_stok`
  MODIFY `id_mutasi` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;


ALTER TABLE `transaksi_grooming`
  MODIFY `id_grooming` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;


ALTER TABLE `transaksi_pethotel`
  MODIFY `id_pethotel` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

ALTER TABLE `user`
  MODIFY `id_user` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

ALTER TABLE `riwayat_stok`
  ADD CONSTRAINT `riwayat_stok_ibfk_1` FOREIGN KEY (`id_barang`) REFERENCES `barang` (`id_barang`) ON DELETE CASCADE,
  ADD CONSTRAINT `riwayat_stok_ibfk_2` FOREIGN KEY (`id_user`) REFERENCES `user` (`id_user`);


ALTER TABLE `transaksi_grooming`
  ADD CONSTRAINT `transaksi_grooming_ibfk_1` FOREIGN KEY (`id_pelanggan`) REFERENCES `pelanggan` (`id_pelanggan`) ON DELETE CASCADE,
  ADD CONSTRAINT `transaksi_grooming_ibfk_2` FOREIGN KEY (`id_user`) REFERENCES `user` (`id_user`);


ALTER TABLE `transaksi_pethotel`
  ADD CONSTRAINT `transaksi_pethotel_ibfk_1` FOREIGN KEY (`id_pelanggan`) REFERENCES `pelanggan` (`id_pelanggan`) ON DELETE CASCADE,
  ADD CONSTRAINT `transaksi_pethotel_ibfk_2` FOREIGN KEY (`id_user`) REFERENCES `user` (`id_user`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

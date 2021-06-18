package es.gossan.telefonia.mm.reseller.app.services;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.dto.Province;

@Service
public class ProvinceServiceImpl implements ProvinceService {

    @Override
    public List<Province> getAll() {
        return Arrays.asList(Province.builder().id(2).name("Albacete").build(),

                Province.builder().id(3).name("Alicante").build(),

                Province.builder().id(4).name("Almería").build(),

                Province.builder().id(1).name("Araba/Álava").build(),

                Province.builder().id(33).name("Asturias").build(),

                Province.builder().id(5).name("Ávila").build(),

                Province.builder().id(6).name("Badajoz").build(),

                Province.builder().id(7).name("Balears, Illes").build(),

                Province.builder().id(8).name("Barcelona").build(),

                Province.builder().id(48).name("Bizkaia").build(),

                Province.builder().id(9).name("Burgos").build(),

                Province.builder().id(10).name("Cáceres").build(),

                Province.builder().id(11).name("Cádiz").build(),

                Province.builder().id(39).name("Cantabria").build(),

                Province.builder().id(12).name("Castellón").build(),

                Province.builder().id(51).name("Ceuta").build(),

                Province.builder().id(13).name("Ciudad Real").build(),

                Province.builder().id(14).name("Córdoba").build(),

                Province.builder().id(15).name("Coruńa, A").build(),

                Province.builder().id(16).name("Cuenca").build(),

                Province.builder().id(20).name("Gipuzkoa").build(),

                Province.builder().id(17).name("Girona").build(),

                Province.builder().id(18).name("Granada").build(),

                Province.builder().id(19).name("Guadalajara").build(),

                Province.builder().id(21).name("Huelva").build(),

                Province.builder().id(22).name("Huesca").build(),

                Province.builder().id(23).name("Jaén").build(),

                Province.builder().id(24).name("León").build(),

                Province.builder().id(25).name("Lleida").build(),

                Province.builder().id(27).name("Lugo").build(),

                Province.builder().id(28).name("Madrid").build(),

                Province.builder().id(29).name("Málaga").build(),

                Province.builder().id(52).name("Melilla").build(),

                Province.builder().id(30).name("Murcia").build(),

                Province.builder().id(31).name("Navarra").build(),

                Province.builder().id(32).name("Ourense").build(),

                Province.builder().id(34).name("Palencia").build(),

                Province.builder().id(35).name("Palmas, Las").build(),

                Province.builder().id(36).name("Pontevedra").build(),

                Province.builder().id(26).name("Rioja, La").build(),

                Province.builder().id(37).name("Salamanca").build(),

                Province.builder().id(38).name("Santa Cruz de Tenerife").build(),

                Province.builder().id(40).name("Segovia").build(),

                Province.builder().id(41).name("Sevilla").build(),

                Province.builder().id(42).name("Soria").build(),

                Province.builder().id(43).name("Tarragona").build(),

                Province.builder().id(44).name("Teruel").build(),

                Province.builder().id(45).name("Toledo").build(),

                Province.builder().id(46).name("Valencia").build(),

                Province.builder().id(47).name("Valladolid").build(),

                Province.builder().id(49).name("Zamora").build(),

                Province.builder().id(50).name("Zaragoza").build());
    }

}

package com.example.ternakku.uicontroller.route

import com.example.ternakku.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail"
    override val titleRes = R.string.detail_judul
    const val idTernakArg = "idTernak"
    const val routeWithArgs = "detail/{idTernak}"
}

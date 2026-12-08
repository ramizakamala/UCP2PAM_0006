package com.example.ternakku.uicontroller.route

import com.example.ternakku.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit"
    override val titleRes = R.string.edit_judul
    const val idTernakArg = "idTernak"
    const val routeWithArgs = "edit/{idTernak}"
}

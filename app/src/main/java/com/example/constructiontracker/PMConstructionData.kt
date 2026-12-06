package com.example.constructiontracker

data class PMConstructionData(
    var id: Long = 0L,
    var title: String = "",
    var desc: String = "",
    var eircode: String = "",
    var x: Double = 0.0,
    var y: Double = 0.0,
    var imageUri: String? = null
)
{
    fun validate() {
        require(title.isNotBlank()) {
            "Name must not be empty."
        }

        require(
            Regex("^([AC-FHKNPRTV-Y][0-9]{2}) ?[0-9AC-FHKNPRTV-Y]{4}$", RegexOption.IGNORE_CASE)
                .matches(eircode.trim())
        ) {
            "Eircode is required and must be in the format A65 F4E2."
        }

        require(x.isFinite() && x in -90.0..90.0) {
            "Latitude must be between -90 and 90."
        }

        require(y.isFinite() && y in -180.0..180.0) {
            "Longitude must be between -180 and 180."
        }
    }
}



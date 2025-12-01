package dev.tomco.a26a_10221_retrofit3example

class Movie {

    enum class GENRE {
        ACTION,
        HORROR,
        DRAMA,
        ANIMA,
        KIDS,
        COMEDY
    }


    var title: String? = null
        private set
    var image: String? = null
        private set
    var genre: GENRE? = null
        private set
    var isInNetflix: Boolean = false
        private set
    var duration: Int = 0 // minutes
        private set
    var rating: Double = 0.0
        private set

    fun setTitle(title: String?): Movie {
        this.title = title
        return this
    }

    fun setImage(image: String?): Movie {
        this.image = image
        return this
    }

    fun setGenre(genre: GENRE?): Movie {
        this.genre = genre
        return this
    }

    fun setInNetflix(inNetflix: Boolean): Movie {
        this.isInNetflix = inNetflix
        return this
    }

    fun setDuration(duration: Int): Movie {
        this.duration = duration
        return this
    }

    fun setRating(rating: Double): Movie {
        this.rating = rating
        return this
    }
}
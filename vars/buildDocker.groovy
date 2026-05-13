def call(Map config = [:]) {
    def image = config.image ?: error("'image' parameter is required")
    def tag   = config.tag   ?: env.BUILD_NUMBER
    def file  = config.dockerfile ?: 'Dockerfile'

    echo "🐳 Building ${image}:${tag} using ${file}"
    sh "docker build -t ${image}:${tag} -f ${file} ."
    sh "docker push ${image}:${tag}"
}

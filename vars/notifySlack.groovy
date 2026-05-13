def call(Map config = [:]) {
    def channel = config.channel ?: '#builds'
    def status  = config.status  ?: currentBuild.currentResult
    def color   = status == 'SUCCESS' ? 'good' : 'danger'
    def message = "${env.JOB_NAME} #${env.BUILD_NUMBER} - ${status}"

    // Requires the Slack Notification plugin installed in Jenkins
    slackSend(channel: channel, color: color, message: message)
}

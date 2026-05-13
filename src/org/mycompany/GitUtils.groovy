package org.mycompany

class GitUtils implements Serializable {
    def steps

    GitUtils(steps) {
        this.steps = steps
    }

    String getShortCommit() {
        return steps.sh(
            script: 'git rev-parse --short HEAD',
            returnStdout: true
        ).trim()
    }

    String getBranch() {
        return steps.sh(
            script: 'git rev-parse --abbrev-ref HEAD',
            returnStdout: true
        ).trim()
    }

    String getAuthor() {
        return steps.sh(
            script: 'git log -1 --format="%an"',
            returnStdout: true
        ).trim()
    }
}

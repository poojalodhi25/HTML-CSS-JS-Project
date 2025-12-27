// Basic Physics-based Movement with Double Jump
class Character {
    constructor() {
        this.x = 100;
        this.y = 100;
        this.velocityX = 0;
        this.velocityY = 0;
        this.isJumping = false;
        this.doubleJumpUsed = false;
        this.gravity = 0.5;
        this.jumpPower = -10;
        this.speed = 5;
    }

    moveLeft() {
        this.velocityX = -this.speed;
    }

    moveRight() {
        this.velocityX = this.speed;
    }

    jump() {
        if (!this.isJumping) {
            this.velocityY = this.jumpPower;
            this.isJumping = true;
        } else if (!this.doubleJumpUsed) {
            this.velocityY = this.jumpPower;
            this.doubleJumpUsed = true;
        }
    }

    applyGravity() {
        this.velocityY += this.gravity;
        if (this.y + this.velocityY > groundLevel) {
            this.velocityY = 0;
            this.isJumping = false;
            this.doubleJumpUsed = false;
            this.y = groundLevel;
        }
    }

    update() {
        this.x += this.velocityX;
        this.y += this.velocityY;
        this.applyGravity();
    }

    render() {
        // Rendering logic here, like drawing the character on screen
    }
}

DROP TABLE IF EXISTS `reservations`;
DROP TABLE IF EXISTS `screenings`;
DROP TABLE IF EXISTS `discount_conditions`;
DROP TABLE IF EXISTS `discount_policies`;
DROP TABLE IF EXISTS `movies`;
DROP TABLE IF EXISTS `customers`;

CREATE TABLE `customers` (
                             `id` BIGINT NOT NULL AUTO_INCREMENT,
                             `name` VARCHAR(255) NOT NULL,
                             `created_at` DATETIME     NOT NULL,
                             `updated_at` DATETIME     NOT NULL,
                             PRIMARY KEY (`id`)
)

CREATE TABLE `movies` (
                          `id`            BIGINT       NOT NULL AUTO_INCREMENT,
                          `title`         VARCHAR(255) NOT NULL,
                          `running_time`  BIGINT       NOT NULL COMMENT 'Duration(nanos) 저장',
                          `fee`           DECIMAL(19,2)NOT NULL,
                          `created_at`    DATETIME     NOT NULL,
                          `updated_at`    DATETIME     NOT NULL,
                          PRIMARY KEY (`id`)
) ENGINE=InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE TABLE `discount_policies` (
                                     `id` BIGINT NOT NULL AUTO_INCREMENT,
                                     `movie_id` BIGINT UNIQUE,
                                     `type` VARCHAR(50) NOT NULL,
                                     `amount` DECIMAL(19,2),
                                     `percent` DOUBLE,
                                     `created_at` DATETIME NOT NULL,
                                     `updated_at` DATETIME NOT NULL,
                                     PRIMARY KEY (`id`),
                                     CONSTRAINT `fk_discount_policy_movie`
                                         FOREIGN KEY (`movie_id`)
                                             REFERENCES `movies` (`id`)
                                             ON DELETE CASCADE
) ENGINE=InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE TABLE `discount_conditions` (
                                       `discount_policy_id` BIGINT NOT NULL,
                                       `type` VARCHAR(50) NOT NULL,
                                       `sequence` INT,
                                       `day_of_week` TINYINT,
                                       `start_time` TIME,
                                       `end_time` TIME,
                                       INDEX `idx_cond_policy` (`discount_policy_id`),
                                       CONSTRAINT `fk_condition_policy`
                                           FOREIGN KEY (`discount_policy_id`)
                                               REFERENCES `discount_policies` (`id`)
                                               ON DELETE CASCADE
) ENGINE=InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE TABLE `screenings` (
                              `id` BIGINT       NOT NULL AUTO_INCREMENT,
                              `movie_id` BIGINT NOT NULL,
                              `sequence` INT    NOT NULL,
                              `when_screened` DATETIME NOT NULL,
                              `created_at` DATETIME NOT NULL,
                              `updated_at` DATETIME NOT NULL,
                              PRIMARY KEY (`id`),
                              INDEX `idx_screenings_movie_id` (`movie_id`),
                              CONSTRAINT `fk_screenings_movie`
                                  FOREIGN KEY (`movie_id`)
                                      REFERENCES `movies` (`id`)
                                      ON DELETE CASCADE
) ENGINE=InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

CREATE TABLE `reservations` (
                                `id` BIGINT         NOT NULL AUTO_INCREMENT,
                                `customer_id` BIGINT  NOT NULL,
                                `screening_id` BIGINT NOT NULL,
                                `fee` DECIMAL(19,2) NOT NULL,
                                `audience_count` INT NOT NULL,
                                `created_at` DATETIME NOT NULL,
                                `updated_at` DATETIME NOT NULL,
                                PRIMARY KEY (`id`),
                                INDEX `idx_reservations_customer_id` (`customer_id`),
                                INDEX `idx_reservations_screening_id` (`screening_id`),
                                CONSTRAINT `fk_reservations_customer`
                                    FOREIGN KEY (`customer_id`)
                                        REFERENCES `customers` (`id`)
                                        ON DELETE CASCADE,
                                CONSTRAINT `fk_reservations_screening`
                                    FOREIGN KEY (`screening_id`)
                                        REFERENCES `screenings` (`id`)
                                        ON DELETE CASCADE
) ENGINE=InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

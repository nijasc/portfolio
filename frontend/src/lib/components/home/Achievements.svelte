<script>
    import {m} from '#i18n';
    import Title from '#lib/components/common/Title.svelte';
</script>

<section id="achievements" class="nav-safe">
    <Title index={6}>{m.achievementsAchievements()}</Title>
    <div class="flex flex-row space-x-4 items-end">
        <div class="aura aura-dual bg-orange-900 w-full h-64">
            <div class="card bg-base-200 h-full border border-base-300 justify-between flex flex-col shadow p-4">
                    <div class="w-full h-full flex flex-col justify-between items-center">
                        <span>I was awarded the "best technician" trophy in Judo on a rather large tournament out of all ages, genders and weights.</span>
                        <span class="text-[6rem]">Nr. 1</span>
                    </div>
            </div>
        </div>
        <div class="aura aura-gold w-full h-112">
            <div class="card bg-base-200 h-full border border-base-300 justify-between flex flex-col shadow p-4">
                <div class="w-full h-full flex flex-col justify-between items-center">
                        <span>My app "Hotaru" has reached over 100 downloads in the app store.</span>
                        <span class="text-[6rem]">100+</span>
                    </div>
            </div>
        </div>
        <div class="aura aura-silver w-full h-88">
            <div class="card bg-base-200 h-full border border-base-300 justify-between flex flex-col shadow p-4">
                <div class="w-full h-full flex flex-col justify-between items-center">
                        <span>More than 10 seniors have received help with computers from me. </span>
                        <span class="text-[6rem]">10+</span>
                    </div>
            </div>
        </div>
    </div>
</section>

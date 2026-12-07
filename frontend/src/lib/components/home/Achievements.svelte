<script>
    import {m} from '#i18n';
    import Title from '#lib/components/common/Title.svelte';
</script>

<section id="achievements" class="nav-safe">
    <Title index={6}>{m.achievementsAchievements()}</Title>
    <div class="flex flex-row space-x-4 items-end">
        <div class="aura aura-dual bg-orange-900 w-full h-64">
            <div class="card bg-base-200 h-full border border-base-300 justify-between flex flex-col shadow p-4">
                <div class="card-body">
                    <div class="w-full">
                        <span class="text-[6rem]">Nr. 1</span>
                    </div>
                </div>
            </div>
        </div>
        <div class="aura aura-gold w-full h-112">
            <div class="card bg-base-200 h-full border border-base-300 justify-between flex flex-col shadow p-4">

                <div class="card-body">
                    <div class="w-full">
                        <span class="text-[6rem]">1.</span>
                    </div>
                </div>
            </div>
        </div>
        <div class="aura aura-silver w-full h-88">
            <div class="card bg-base-200 h-full border border-base-300 justify-between flex flex-col shadow p-4">
                <div class="card-body">
                    <div class="w-full">
                        <span class="text-[6rem]">2.</span>
                    </div>
                </div>
            </div>
        </div>
    </div>
</section>
